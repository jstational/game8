import org.gradle.jvm.tasks.Jar
import java.nio.file.*
import java.io.*
import java.util.zip.*
import java.util.*

plugins {java}

// latest: depend on the latest release of mindustry
// be: depend on the very latest commit of mindustry
// v<number>: depend on a specific commit
val mindustryVersion = "latest"

// latest: latest java version
// mindustryJavaVersion: java version that mindustry uses
// <number>: a specific version
val javaVersion = "mindustryJavaVersion"

java {
    val ver = if(javaVersion == "latest") JavaVersion.entries.last() else if(javaVersion == "mindustryJavaVersion") JavaVersion.VERSION_17 else try {JavaVersion.toVersion(javaVersion)} catch(e: IllegalArgumentException) {JavaVersion.VERSION_17}

    targetCompatibility = ver
    sourceCompatibility = ver
}

sourceSets.main.get().java.srcDirs(dirs.source.javaSourceDir)
sourceSets.main.get().resources.srcDirs(dirs.assetDir)

fun fileProvInBuildDir(fi: String): Provider<RegularFile> {return layout.buildDirectory.file(fi)}
fun fileInBuildDir(fi: String): File {return fileProvInBuildDir(fi).get().asFile}
fun dirProvInBuildDir(fi: String): Provider<Directory> {return layout.buildDirectory.dir(fi)}
fun dirInBuildDir(fi: String): File {return dirProvInBuildDir(fi).get().asFile}

dependencies {compileOnly(if(mindustryVersion == "be") "Anuken:MindustryBuilds:latest" else "Anuken:Mindustry:" + mindustryVersion)}

val jar = tasks.named<Jar>("jar") {
    archiveFileName.set("jar.jar")
    from(sourceSets.main.get().output)
}

val dex = tasks.register("dex") {
    dependsOn(jar)
    val sdkRoot = System.getenv("ANDROID_HOME") ?: System.getenv("ANDROID_SDK_ROOT") ?: null
    outputs.file(fileProvInBuildDir("libs/dex.zip"))

    doLast {
        if(sdkRoot != null) {
            val d8 = if(System.getProperty("os.name").lowercase().contains("windows")) "d8.bat" else "d8"
            val d8Path = if(sdkRoot.isNotEmpty()) sdkRoot + "/build-tools/33.0.3/" + d8 else d8
            val androidJar = if(sdkRoot.isNotEmpty()) sdkRoot + "/platforms/android-33/android.jar" else "android.jar"

            if(!File(androidJar).exists()) print("android SDK 33 is not installed")
            if(!File(d8Path).exists()) print("android build tools 33.0.3 is not installed")

            fileProvInBuildDir("libs/dex.zip").get().asFile.parentFile.mkdirs()

            val commands = mutableListOf(d8Path, "--min-api", "14", "--output", fileInBuildDir("libs/dex.zip").absolutePath, jar.get().archiveFile.get().asFile.absolutePath)
            val classpaths = configurations.compileClasspath.get().files + configurations.runtimeClasspath.get().files + File(androidJar)
            classpaths.forEach { file ->
                if(file.exists()) {
                    commands.add("--classpath")
                    commands.add(file.absolutePath)
                }
            }

            val process = ProcessBuilder(commands).directory(layout.buildDirectory.asFile.get()).redirectOutput(ProcessBuilder.Redirect.INHERIT).redirectError(ProcessBuilder.Redirect.INHERIT).start()
            val result = process.waitFor()

            if(!fileProvInBuildDir("libs/dex.zip").get().getAsFile().exists()) print("libs/dex.zip does not exist!")
            print("d8 returned " + result)
        } else print("android sdk is not installed")
    }
}

tasks.register<Jar>("deploy") {
    dependsOn(dex)
    archiveFileName.set(project.name + ".jar")

    from(zipTree(fileProvInBuildDir("libs/jar.jar")))
    from(zipTree(fileProvInBuildDir("libs/dex.zip")))

    from(dirs.coreDir) {include("assets/**")}
    from(projectDir) {include("mod.json")}
}

repositories {mavenCentral()
    ivy { // version
        url = uri("https://github.com/")

        patternLayout {artifact("/[organisation]/[module]/releases/download/[revision]/dependencies.jar")}
        metadataSources {artifact()}
    }
    ivy { // latest
        url = uri("https://github.com/")

        patternLayout {artifact("/[organisation]/[module]/releases/[revision]/download/dependencies.jar")}
        metadataSources {artifact()}
    }
    ivy { // newest commit
        url = uri("https://github.com/")

        patternLayout {artifact("/[organisation]/[module]/releases/download/master/[revision].jar")}
        metadataSources {artifact()}
    }
}