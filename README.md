# Лабораторная работа №1 по курсу "Архитектура корпоративных систем"
Выполнили: студенты группы 6131-010402D _Маслюк Александр_ и _Юдина Алёна_.

## Application with common JavaEE architecture
### Общая задача
Нужно разработать приложение, используя стандартную архитектуру и технологии JavaEE. Оно должно состоять из трёх слоёв (данные, логика, представление) и обеспечивать работу с базой данных.

### Задание 1
1. Скачайте сервер приложений GlassFish.
2. Установите его, распаковав архив.
3. Запустите сервер приложений.
4. Откройте административную консоль и изучите её возможности.

Запуск сервера приложений GlassFish реализовывался с помощью следующей команды:

C:\путь\к\glassfish\bin\asadmin start-domain

На скриншоте представлен пример использования команды и успешный запуск:
<img width="1088" height="805" alt="image" src="https://github.com/user-attachments/assets/eaa1e2d2-43a1-4f46-9970-10d0270c8519" />

Проверить, что сервер работает корректно, можно с помощью команды ``asadmin list-domains``, остановить работу сервера можно с помощью команды ``asadmin stop-domain``.

С помощью ``http://localhost:4848`` можно открыть административную консоль сервера приложений GlassFish, где есть возможности настраивать соединения с базой данных, управлять конфигурацией сервера и др.

<img width="1596" height="853" alt="image" src="https://github.com/user-attachments/assets/53fb99e4-173a-4f72-a97b-1cf129498513" />

### Задание 2
В качестве SQL СУБД была выбрана программа PostgreSQL версии 17.1

### Задание 3

В качестве предметной области было выбрано образование в сфере танцев.

Сущности:
1. Учитель танцев хранит информацию о преподавателях (например, имя, контактные данные и возраст).
2. Урок танцев связан с учителем танцев и хранит информацию о занятиях (например, стиль танца, расписание и уровень подготовки учащихся).

Ниже представлен скрипт для создания таблиц dance_lesson и dance_teacher:

```
CREATE TABLE dance_teacher (
    teacher_id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age BIGINT,
    phone VARCHAR(25)
);

CREATE TABLE dance_lesson (
    lesson_id SERIAL PRIMARY KEY,
    style VARCHAR(100) NOT NULL,
    level VARCHAR(100) NOT NULL,
    schedule  VARCHAR(200),
    teacher_id BIGINT NOT NULL,
    CONSTRAINT fk_teacher
        FOREIGN KEY (teacher_id)
        REFERENCES Teacher (teacher_id)
        ON DELETE CASCADE
);
```

Ниже представлены примеры того, как выглядят итоговые таблицы:

<img width="520" height="158" alt="image" src="https://github.com/user-attachments/assets/c3518b28-f6e1-4fe7-8ee2-270a8aadc46c" />

Таблица сущности _dance_teacher_

<img width="710" height="124" alt="image" src="https://github.com/user-attachments/assets/56fed023-75b9-46ad-8396-48d2e1907333" />

Таблица сущности _dance_lesson_

### Задание 4

Класс DanceLesson содержит поля для хранения информации о занятии. 
Класс DanceTeacher содержит поля для хранения данных о преподавателе.
Обе сущности подготовлены для использования с Entity Persistence через аннотации JPA. Аннотация `@Entity` сообщает, что классы являются сущностями, а `@Id` и `@GeneratedValue` определяют ключи. Данные классы могут быть использованы для работы с EntityManager.

Настроен `persistence.xml` для подключения к базе данных PostgreSQL.

### Задание 5
В данном пункте реализована бизнес-логика для управления учителями танцев и занятиями с использованием сервисных классов.

### Задание 6
Для реализации пользовательского интерфейса использованы Java Servlets, которые обеспечивают обработку HTTP-запросов и передачу данных от клиента к серверу и обратно.

DanceLessonServlet и DanceTeacherServlet отвечают за обработку запросов на страницы, связанные с занятиями и педагогами соответственно. HelloServlet перенаправляет пользователя на главную страницу.

Для отображения данных о студиях и занятиях созданы JSP-страницы:
- _index.jsp_ - страница с приветствием и ссылками на страницы студий и занятий;
- _danceLessonList.jsp_ - страница отображает список всех занятий, здесь выводятся такие данные, как ID, стиль, уровень, расписание и ID педагога для каждого занятия;
- _danceTeacherList.jsp_ - страница отображает список всех педагогов, тут выводятся данные о них: ID, ФИО, возраст и номер телефона.

### Задание 7
В рамках этой задачи были интегрированы все ранее реализованные компоненты.
С помощью mvn clean install запускается приложение и создается war-файл, который загружается на сервер GlassFish в раздел Applications. Также ранее были настроены JDBC Resources и Connection Pools.
<img width="1623" height="798" alt="image" src="https://github.com/user-attachments/assets/1ea7bd3e-7d6f-4b2d-a643-4810d387d163" />

Далее с помощью http://localhost:8080/ или при нажатии кнопки Launch можно увидеть работу приложения.


_----------UPD:----------_

Добавлена реализация редактирования и удаления, всё представлено на скринах ниже!
(у нас почему-то кнопка добавления\редактирования совершенно нездорового размера (припухлая :stuck_out_tongue_winking_eye:) не знаем в чём проблема, но что есть - то есть)

_----------UPD:----------_


<img width="856" height="327" alt="image" src="https://github.com/user-attachments/assets/e7a378dd-ad98-49b0-a0b4-71bbf17ec812" />
<img width="1340" height="789" alt="image" src="https://github.com/user-attachments/assets/0be28c77-5b80-4bc5-9fb9-486c5fc52b2e" />
<img width="1255" height="746" alt="image" src="https://github.com/user-attachments/assets/5fd7d65e-dd2e-47b3-b6c2-2890ce298a4c" />


Ниже представлен пример работы функции добавления, редактирования и удаления нового занятия:
<img width="1325" height="798" alt="image" src="https://github.com/user-attachments/assets/75164540-b3ca-43d6-91ea-d3dc7fb0ef92" />
<img width="1271" height="835" alt="image" src="https://github.com/user-attachments/assets/78ba891e-a1fc-4a4a-9c15-1515fb186c63" />
Всё добавилось в Postgre!
<img width="753" height="226" alt="image" src="https://github.com/user-attachments/assets/81f86a53-805b-4750-ab60-5303264b8754" />

При нажатии кнопки `Edit` поля ниже и кнопка `Add Dance Lesson` меняются под изменение записи

<img width="1330" height="827" alt="image" src="https://github.com/user-attachments/assets/fffd4a35-9cc5-41ab-93d3-ac82e3b38218" />

Изменим поля `level`, `teacher` и `schedule`.

<img width="1338" height="778" alt="image" src="https://github.com/user-attachments/assets/8c7df8ed-dd11-4672-abf7-4bf3544ce008" />

После нажатия кнопки поля изменились!:sunglasses:

<img width="1354" height="781" alt="image" src="https://github.com/user-attachments/assets/cc739322-1706-4fe4-a198-d71c4b9590a7" />
<img width="767" height="248" alt="image" src="https://github.com/user-attachments/assets/fbab7a11-dfb4-47a9-948b-8ef3e4cbfdc5" />

При нажатии кнопки `Delete` появляется сообщение, которое просит пользователя подтвердить удаление записи
<img width="1460" height="643" alt="image" src="https://github.com/user-attachments/assets/97ff336f-65a7-467d-8971-b12a4ae73195" />

Если нажать `OK` то запись будет удалена
<img width="1177" height="786" alt="image" src="https://github.com/user-attachments/assets/2cfdc13e-a41e-432a-928a-854a3d632afe" />
<img width="876" height="271" alt="image" src="https://github.com/user-attachments/assets/104c562b-e7ca-40e9-8ffc-047c9161e399" />

Для работы с `Teachers` весь функционал аналогичен!

После завершения работы с GlassFish необходимо завершить работу сервера c помощью команды
asadmin stop-domain
Пример работы команды представлен ниже:
<img width="822" height="138" alt="image" src="https://github.com/user-attachments/assets/0dba7cb5-cc0c-43a5-b866-1895a946b3ce" />
