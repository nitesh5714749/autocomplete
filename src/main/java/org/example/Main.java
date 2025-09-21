package org.example;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

public class Main {
    public static void main(String[] args) {
        System.out.println("Server started 0");
        Indexer indexer = new Indexer();
        indexer.buildIndex("/Users/manismac/IdeaProjects/Test12/src/main/resources/title.basics.csv"); // path to your CSV

        // 2. Create searcher
        Searcher searcher = new Searcher(indexer.getIndex());
        System.out.println("Server started 11");

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add(staticFiles -> {
                staticFiles.hostedPath = "/";              // URL path prefix
                staticFiles.directory = "public";          // folder inside resources
                staticFiles.location = Location.CLASSPATH; // serve from resources
            });
        }).start(8000);

        // 3. Start Javalin server
        //Javalin app = Javalin.create().start(8000);
        System.out.println("Server started 1");
        // 4. Autocomplete endpoint
        app.get("/autocomplete", ctx -> {
            String query = ctx.queryParam("q");
            if (query == null || query.isEmpty()) {
                ctx.json("[]");
            } else {
                ctx.json(searcher.searchWithIdAndTitle(query, 100));
            }
        });

        app.get("/movie", ctx -> {
            String id = ctx.queryParam("id");
            if (id == null || id.isEmpty()) {
                ctx.status(400).result("Missing id");
            } else {
                Movie movie = searcher.getMovieById(id);
                if (movie == null) {
                    ctx.status(404).result("Movie not found");
                } else {
                    ctx.json(movie);
                }
            }
        });

        System.out.println("Server started on http://localhost:7000");
    }
}