# Movie Search Application

This is a simple movie search application that uses Apache Lucene to index and search a dataset of movies. It provides a web interface with an autocomplete search box to find movies.

## Features

*   Indexes a CSV file of movies.
*   Provides an autocomplete search endpoint (`/autocomplete`).
*   Provides an endpoint to fetch movie details by ID (`/movie`).
*   Uses Javalin for the web server.

## Technologies Used

*   Java
*   Maven
*   Apache Lucene
*   Javalin
*   OpenCSV

## Data Source

The movie data is from IMDb. You can download the dataset from [https://datasets.imdbws.com/](https://datasets.imdbws.com/).

## How to Run

1.  Make sure you have Java and Maven installed.
2.  Download the `title.basics.tsv.gz` file from the [IMDb datasets website](https://datasets.imdbws.com/). Unzip it to get `title.basics.tsv`. Rename this file to `title.basics.csv` and place it in the `src/main/resources` directory. The `Indexer` class uses this file to create the search index.
3.  Run the application using the `main` method in the `Main` class.
4.  The server will start on `http://localhost:8000`.
5.  Open `http://localhost:8000` in your browser to use the application.
