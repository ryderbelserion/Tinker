plugins {
    `config-publish`
    `shadow-plugin`
}

dependencies {
    api(libs.bundles.tinylog)
    api(libs.jspecify)
}