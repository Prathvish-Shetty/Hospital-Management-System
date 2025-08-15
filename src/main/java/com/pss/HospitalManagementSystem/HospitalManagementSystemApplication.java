package com.pss.HospitalManagementSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;


@SpringBootApplication
@RestController
public class HospitalManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalManagementSystemApplication.class, args);
	}

    @GetMapping
    public String hello(){
        return "hello world";
    }

    @Bean
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }
}

/*
Lombok is a library that helps to reduce boilerplate code in java classes by automatically generating
getters, setters, constructors and other common methods

log4j2 library
widely used logging library in java ecosystem
performant
flexibility

logger interface
errors
warn
info
debug

optional
container object that may or may not contain non-null values
prevent null pointer exceptions

pagination is a technique to divide a large set of data into smaller, manageable chunks or pages
instead of displaying all records at once, you show a limited number of records per page;
This is particularly useful for improving performance and user experience when dealing with
large datasets

page : a subset of total records
page size : the number of records displayed on each page
current page : the page number currently being viewed
total pages : the total number of pages available based on the dataset and page size

response fields - pagination
content: An array of patient records for the current page
pageable: Metadata about the pageable request
last: Indicates if this is the last page.
totalElements: The total number of records in the dataset.
totalPages: The total number of pages available.
size: The number of records per page (page size).
number: The current page number (starting from 0).
first: Indicates if this is the first page.
numberOfElements: The number of records in the current page.
empty: Indicates if the current page is empty.

Pagination in Spring Boot
Spring Boot provides built-in support for pagination via the Spring Data JPA repository. The core concept involves the Pageable interface and the Page class.
Key Components:
1. Pageable: Interface for pagination information (like page number and size).
2. Page: Interface for a page of data, including the content and pagination metadata.

Monitoring
Monitoring refers to the process of continuously observing and checking the performance, health, and functionality
of an application or system. The goal is to ensure the system operates as expected, to detect issues promptly,
and to gather data for analysis and improvement. Monitoring typically involves tracking metrics such as CPU usage,
memory usage, response times, error rates, and application logs.

Monitoring with Respect to Spring Boot
In Spring Boot, monitoring involves using various tools and techniques to track the performance and health of
your application. Spring Boot provides several built-in and external tools to facilitate monitoring, including:
1. Spring Boot Actuator: A set of built-in endpoints that provide insights into the application.
2. Micrometer: An application metrics facade to integrate with various monitoring systems.
3. External Monitoring Tools: Tools like Prometheus, Grafana, ELK Stack (Elasticsearch, Logstash, Kibana), and
others can be used to collect and visualize metrics and logs.

localhost:8080/actuator/health
localhost:8080/actuator/metrics

Webhooks
Definition: Webhooks are automated messages sent from apps when something happens.
They have a message (or payload) and are sent to a unique URL ( webhook URL) defined by the user.
Usage: Commonly used to send real-time data to other applications.
For example, GitHub sends webhooks when code is pushed, and payment gateways send webhooks when
a transaction is completed.

Example:
A webhook URL might look like: https://yourapp.com/webhook
When an event occurs, an HTTP POST request with event data is sent to this URL.

when payment is done, automated msg is sent by payment gateway to swiggy at unique url

use case here:
whenever you try to schedule an schedule an appointment, and if the appointment is successfully scheduled
send an automated message on the webhook url

webhook producer with unique url exposed over which the automated message will be received :
http://localhost:8081/webhook
automated message will be sent by hms
 */
