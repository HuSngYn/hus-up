package dev.husup

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class HusUpApplication

fun main(args: Array<String>) {
    runApplication<HusUpApplication>(*args)
}
