plugins {
    id("dev.slne.surf.surfapi.gradle.paper-plugin")
}

surfPaperPluginApi {
    mainClass("dev.slne.surf.placeholder.paper.PaperMain")
    authors.add("red")
    foliaSupported(true)

    generateLibraryLoader(false)
}