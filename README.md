# Проект по автоматизации тестирования API для сайта [book-club.qa.guru](https://book-club.qa.guru/)
<p align="center"><a href="https://book-club.qa.guru/"><img src="/media/logo/QA-Guru-Logo-White-Temp.svg" align="center"  height="150"  alt="book-club.qa.guru"/></a></p>

> book-club.qa.guru - сервис, предоставляющий публичный API для практики тестирования и разработки

## Содержание:

- [Технологии и инструменты](#tools)
- [Тестовое покрытие](#cases)
- [Локальный запуск тестов](#localrun)
- [Запуск тестов в Jenkins](#remoterun)
- [Allure отчёт](#report)
- [Интеграция с Allure TestOps](#testops)
- [Интеграция с Jira](#jira)
- [Уведомления в Telegram](#telegram)


<a id="tools"></a>

## Технологии и инструменты:

<div align="center">
<a href="https://www.jetbrains.com/idea/"><img alt="InteliJ IDEA" height="50" src="media/images/icons/IntelliJ_IDEA.png" width="50"/></a>
<a href="https://github.com/"><img alt="GitHub" height="50" src="media/images/icons/GitHub.png" width="50"/></a>  
<a href="https://www.java.com/"><img alt="Java" height="50" src="media/images/icons/Java_logo.png" width="50"/></a>
<a href="https://gradle.org/"><img alt="Gradle" height="50" src="media/images/icons/Gradle.png" width="50"/></a>  
<a href="https://junit.org/junit5/"><img alt="JUnit 5" height="50" src="media/images/icons/JUnit5.png" width="50"/></a>
<a href="https://rest-assured.io/"><img alt="RestAssured" height="50" src="media/images/icons/RestAssured.png" width="50"/></a>
<a href="https://www.jenkins.io/"><img alt="Jenkins" height="50" src="media/images/icons/Jenkins.png" width="50"/></a>
<a href="https://github.com/allure-framework/"><img alt="Allure Report" height="50" src="media/images/icons/AllureReports.png" width="50"/></a>
<a href="https://qameta.io/"><img alt="Allure TestOps" height="50" src="media/images/icons/AllureTestOps.svg" width="50"/></a>
<a href="https://www.atlassian.com/software/jira"><img alt="Jira" height="50" src="media/images/icons/Jira.png" width="50"/></a>  
<a href="https://telegram.org/"><img alt="Telegram" height="50" src="media/images/icons/Telegram.png" width="50"/></a>
</div>

<p></p>

Автотесты для данного проекта написаны на <code>Java</code> с использованием библиотеки <code>REST-assured</code> для взаимодействия с REST api.

В качестве фреймворка для запуска тестов используется <code>Junit5</code>, а в качестве сборщика проекта - <code>Gradle</code>. Произведена настройка CI в <code>Jenkins</code>.

По результатам каждого тестового прогона создаётся <code>Allure</code> отчёт для визуализации результатов прогона.

Для тест-менеджмента настроена интеграция с <code>Allure TestOps</code>, которая, в свою очередь, интегрирована с таск-трекером <code>Jira</code>

После прогона тестов <code>Telegram</code> бот присылает сообщение с информацией о прошедшем прогоне

<a id="cases"></a>

## Тестовое покрытие:

### Регистрация пользователя
🔎 Проверка успешной регистрации
🔎 Проверка негативных сценариев

### Авторизация пользователя
🔎 Проверка успешной авторизации
🔎 Проверка негативных сценариев

### Клубы
🔎 Проверка различных сценариев валидации при создании клуба

### Отзывы клуба
🔎 Проверка различных сценариев: создание, отображение, удаление

<a id="localrun"></a>

## Локальный запуск тестов
Для локального запуска тестов из IDE или из терминала необходимо выполнить следующую команду

```
gradle clean test
```

<a id="remoterun"></a>

## Запуск тестов в [Jenkins](https://jenkins.qa.guru/job/zuuma2317_bookclub_api_tests/)

Для запуска тестов в Jenkins нужно нажать на кнопку Build Now в соответствующей сборке


<p align="center">

<img src="media/images/screenshots/screen1.png">

</p>


<a id="report"></a>


## [Allure отчёт](https://jenkins.qa.guru/job/zuuma2317_bookclub_api_tests/3/allure/#)

### Графики


<p align="center">

<img src="media/images/screenshots/screen2.png">

</p>


### Тесты


<p align="center">

<img src="media/images/screenshots/screen3.png">

</p>


<a id="testops"></a>


## Интеграция с [Allure TestOps](https://allure.qa.guru/project/5485/test-cases?treeId=10713)


<p align="center">

<img src="media/images/screenshots/screen4.png">

</p>


<a id="jira"></a>


## Интеграция с [Jira](https://jira.qa.guru/browse/MUL-111)


<p align="center">

<img src="media/images/screenshots/screen5.png">

</p>


<a id="telegram"></a>


## Уведомление в Telegram


По результатам каждого прогона тестов в Jenkins отправляется сообщение в Telegram. Сообщение содержит информацию о прогоне, а также диаграмму со статистикой прохождения тестов.


<p align="center">

<img src="media/images/screenshots/screen6.png" width="400">

</p>