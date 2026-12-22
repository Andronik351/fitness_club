# Фитнес-клуб (вариант 10), ЛР 1

## Запуск
JDK 21+, в VS Code расширения Extension Pack for Java и REST Client.
Открыть папку, запустить `FitnessApplication` кнопкой Run (или `mvn spring-boot:run`).
Примеры запросов: `requests.http`. Данные хранятся в памяти.

## Git (студент 2)
Общий каркас (если напарник ещё не залил свой, согласуйте, кто его коммитит):

    git init -b main
    git add pom.xml .gitignore README.md src/*FitnessApplication.java src/*Exception*.java src/*BaseEntity.java src/*CrudStore.java
    git commit -m "Каркас проекта"
    git remote add origin <URL>
    git push -u origin main

Свой модуль, один коммит и PR:

    git switch -c student2
    git add requests.http src/*Member*.java src/*Visit*.java src/*Gateway*.java
    git commit -m "Модуль абонементов и посещений"
    git push -u origin student2

Если каркас уже есть в репозитории: вместо первого блока сделайте git clone и скопируйте только свои файлы.

## Объединение с модулем расписания
Напарнику нужен компонент, реализующий SessionGateway (дата сеанса и занятие места).
После этого StubSessionGateway удаляется: двух реализаций быть не должно.
