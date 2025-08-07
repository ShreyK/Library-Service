# Library Service

This is a service that allows users to get, add, update, and
delete books and users part of the library.

It also allows keeping records of books reserved by users.
- Defaults to 7 days for due-dates from date of reservation.
- Users table stores a balance that updates once a book is returned.


# Setup
## Installation
- Docker [Install Docker](https://www.docker.com/get-started/)
- Intellij [Install Intellij](https://www.jetbrains.com/idea/download/?section=mac)
- Postman [Install Postman](https://www.postman.com/downloads/)

## Clone the repo locally
`git clone https://github.com/ShreyK/Library-Service`

## Run postgres locally
Run `docker-compose up --build` in a terminal under the Holidays repo

## Run the application using your IDE of choice
Recommended to use Intellij

## Use the postman collection
Import the postman collection in the repo to use the endpoints easily.

# Endpoints
Check postman.collection for a list of endpoints.
