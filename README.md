# Data-for-Social-Good-Project

# Unit 2 - Data for Social Good Project

## Introduction

Software engineers develop programs to work with data and provide information to a user. Each user has different needs based on the information they are looking for from data. Your goal is to create a data analysis program for your user that stores and analyzes data to provide the information they need.

## Requirements

Use your knowledge of object-oriented programming, one-dimensional (1D) arrays, and algorithms to create your data analysis program:
- **Write a class** – Write a class to represent your user or business and store and analyze their data with no-argument and parameterized constructors.
- **Create at least two 1D arrays** – Create at least two 1D arrays to store the data that your user needs information about.
- **Write a method** – Write a method that finds or manipulates the elements in a 1D array to provide the information your user needs.
- **Implement a toString() method** – Write a toString() method that returns general information about the data (for example, number of values in the dataset).
- **Document your code** – Use comments to explain the purpose of the methods and code segments and note any preconditions and postconditions.

## User Story 

As an avid music listener, I would want to know the most trending current artists so I can predict song popularity.

Question 1
Who's the most listened to artist?
Question 2
What ranking is the song/artist in?
Question 3
What is the name of the song?

## Dataset 

Dataset: https://www.kaggle.com/datasets/nelgiriyewithana/most-streamed-spotify-songs-2024 
- **Artist** (String) - name of the artist 
- **Title** (String) - name of the song 
- **Streams** (int) - number of streams in millions
- **Popularity** (int) - popularity for song on spotify 

## UML Diagram 

![UML Diagram for my project](umlimage.png) 

## Description 

My project demonstrates a solution to a user story which is "As an avid music listener, I would want to know the most trending current artists so I can predict song popularity.". It features two main things which is my data runner and my user story with all my methods. My UML diagram above features all my methods along with the instance variables I assigned for each class. I used a scanner method so that we can use user input and print it out. I set default values using no argument constructor along with a parameterized constructor for each class. In my tester class I was able to demonstrate how I used my toString method. I was also able to showcase how the scanner class helped user inputs to help print out the information after analysing the data for what my user wanted.