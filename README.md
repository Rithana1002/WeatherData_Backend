Weather Data REST API

Project Overview:

  This project is a RESTful Weather Data API built using Spring Boot and MongoDB.
  The application automatically loads weather records from a CSV file into MongoDB when the application starts and provides multiple API endpoints to query and analyze the data.

The system demonstrates:
    Clean layered architecture
    Data ingestion from CSV
    RESTful API development
    DTO pattern implementation
    Stream API usage
    Statistical computation (min, max, median)
    MongoDB integration with Spring Data
End Points:
    http://localhost:8080/weather/all
    http://localhost:8080/weather/month?month=2
    http://localhost:8080/weather/stats?year=1996

Structure:
    <img width="364" height="651" alt="image" src="https://github.com/user-attachments/assets/25bb5ef0-3f7c-46d6-b0da-6519eddea850" />

Output:
   WeatherAll: <img width="1861" height="700" alt="image" src="https://github.com/user-attachments/assets/69e39dc4-907e-4f55-9d71-737a3a7790b9" />
   Month:      <img width="364" height="651" alt="image" src="https://github.com/user-attachments/assets/fb660b63-4ab7-4242-9c40-90e8674bb6a0" />
   Year:       <img width="913" height="150" alt="image" src="https://github.com/user-attachments/assets/b9b1426e-3556-448c-a829-2444967605d7" />



