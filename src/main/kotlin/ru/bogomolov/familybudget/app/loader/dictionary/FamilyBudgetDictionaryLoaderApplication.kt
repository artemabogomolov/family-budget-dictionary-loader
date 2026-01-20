package ru.bogomolov.familybudget.app.loader.dictionary

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication

/**
 * Приложение для загрузки справочников из внешних доверенных ресурсов.
 */
@SpringBootApplication
object FamilyBudgetDictionaryLoaderApplication {
  /**
   *  Метод запуска приложения.
   */
  @JvmStatic
  fun main(args: Array<String>) {
    SpringApplication.run(arrayOf(FamilyBudgetDictionaryLoaderApplication::class.java), args)
  }
}