plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.listycitylab3"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.listycitylab3"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.0.1")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.0.1")
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}

tasks.register<Javadoc>("androidJavadoc") {
    // Cast to BaseExtension to access bootClasspath
    val androidExtension = project.extensions.getByName("android") as com.android.build.gradle.BaseExtension
    
    // Explicitly include the source files and the classpath
    source = files(androidExtension.sourceSets.getByName("main").java.srcDirs).asFileTree
    
    // Ensure the task runs after compilation to have a complete classpath
    dependsOn("compileDebugJavaWithJavac")
    
    val compileTask = tasks.getByName("compileDebugJavaWithJavac") as JavaCompile
    classpath = files(androidExtension.bootClasspath) + compileTask.classpath

    // Define the output directory relative to the project root for visibility
    setDestinationDir(file("${projectDir}/javadoc"))
    
    options {
        this as StandardJavadocDocletOptions
        // Use a compatible version of the links
        links("https://developer.android.com/reference")
        links("https://docs.oracle.com/javase/8/docs/api/")
        
        // Add necessary arguments for modern Javadoc tools
        addStringOption("Xdoclint:none", "-quiet")
        addStringOption("encoding", "UTF-8")
        addStringOption("charSet", "UTF-8")
    }
    
    exclude("**/R.java", "**/BuildConfig.java")
}
