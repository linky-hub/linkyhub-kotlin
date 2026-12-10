package net.linkyhub.kotlin

import java.net.URI
import net.linkyhub.kotlin.LinkyHub
import net.linkyhub.kotlin.apis.LinksApi
import net.linkyhub.kotlin.apis.ProfileApi
import net.linkyhub.kotlin.models.LinksCreateRequest

// Compiled, never run: keeps the README quick start honest.
@Suppress("unused")
fun readmeQuickStart() {

    val hub = LinkyHub.withApiKey(System.getenv("LINKYHUB_API_KEY")) // a personal API key

    // Who am I?
    val me = hub.api(::ProfileApi).profileGet().data
    println(me.username)

    // Short links
    val links = hub.api(::LinksApi)
    println(links.linksList().data.size)
    links.linksCreate(LinksCreateRequest(destination = URI("https://example.com")))
}
