package dev.husup

import org.springframework.boot.fromApplication
import org.springframework.boot.with

fun main(args: Array<String>) {
    fromApplication<HusUpApplication>().with(TestcontainersConfiguration::class).run(*args)
}
