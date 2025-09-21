package org.example;

import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.analysis.standard.StandardAnalyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.index.IndexReader;
import org.apache.lucene.index.Term;
import org.apache.lucene.queryparser.classic.QueryParser;
import org.apache.lucene.search.*;
import org.apache.lucene.store.Directory;

import java.util.ArrayList;
import java.util.List;

public class Searcher {

    private final Directory index;
    private final Analyzer analyzer = new StandardAnalyzer();

    public Searcher(Directory index) {
        this.index = index;
    }

    public List<String> search(String queryStr, int maxResults) {
        List<String> results = new ArrayList<>();

        try (IndexReader reader = DirectoryReader.open(index)) {
            IndexSearcher searcher = new IndexSearcher(reader);
            QueryParser parser = new QueryParser("title", analyzer);
            Query query = parser.parse(queryStr + "*"); // prefix search
            TopDocs topDocs = searcher.search(query, maxResults);

            for (ScoreDoc sd : topDocs.scoreDocs) {
                results.add(searcher.doc(sd.doc).get("title"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return results;
    }

    public List<Movie> searchWithIdAndTitle(String queryStr, int maxResults) {
        List<Movie> results = new ArrayList<>();
        try (IndexReader reader = DirectoryReader.open(index)) {
            IndexSearcher searcher = new IndexSearcher(reader);
            QueryParser parser = new QueryParser("title", analyzer);
            Query query = parser.parse(queryStr + "*");
            TopDocs topDocs = searcher.search(query, maxResults);

            for (ScoreDoc sd : topDocs.scoreDocs) {
                Document doc = searcher.doc(sd.doc);
                results.add(new Movie(
                        doc.get("id"),
                        doc.get("title"),
                        doc.get("year"),
                        doc.get("runtime")
//                        doc.get("genres")

                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return results;
    }

    public Movie getMovieById(String id) {
        try (IndexReader reader = DirectoryReader.open(index)) {
            IndexSearcher searcher = new IndexSearcher(reader);
            TermQuery query = new TermQuery(new Term("id", id));
            TopDocs docs = searcher.search(query, 1);

            if (docs.totalHits.value > 0) {
                Document doc = searcher.doc(docs.scoreDocs[0].doc);
                return new Movie(
                        doc.get("id"),
                        doc.get("title"),
                        doc.get("year"),
                       doc.get("runtime")
//                        doc.get("genres")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
