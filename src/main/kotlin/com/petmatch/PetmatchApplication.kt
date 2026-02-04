package com.petmatch

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class PetmatchApplication

fun main(args: Array<String>) {
    runApplication<PetmatchApplication>(*args)
}
