package org.example;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReaderBuilder;
import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.analysis.standard.StandardAnalyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.document.StoredField;
import org.apache.lucene.document.StringField;
import org.apache.lucene.document.TextField;
import org.apache.lucene.index.IndexWriter;
import org.apache.lucene.index.IndexWriterConfig;
import org.apache.lucene.store.ByteBuffersDirectory;
import org.apache.lucene.store.Directory;
import com.opencsv.CSVReader;

import java.io.FileReader;

public class Indexer {

    private final Directory index = new ByteBuffersDirectory();
    private final Analyzer analyzer = new StandardAnalyzer();

    public Directory getIndex() {
        return index;
    }

    public void buildIndex(String csvFilePath) {
        try (IndexWriter writer = new IndexWriter(index, new IndexWriterConfig(analyzer));
             CSVReader reader = new CSVReaderBuilder(new FileReader(csvFilePath))
        .withCSVParser(new CSVParserBuilder().withSeparator('\t').build())
                .build()) {

            String[] nextLine;
            reader.readNext(); // skip header

            while ((nextLine = reader.readNext()) != null) {
                // inside buildIndex()
                String id = nextLine[0];        // tconst
                String title = nextLine[2];     // primaryTitle
                String startYear = nextLine[5];
                String runtime = nextLine[7];
                //String genres = nextLine[8];

                Document doc = new Document();
                doc.add(new StringField("id", id, StringField.Store.YES));
                doc.add(new TextField("title", title, TextField.Store.YES));
                doc.add(new StoredField("year", startYear));
                doc.add(new StoredField("runtime", runtime));
                //doc.add(new StoredField("genres", genres));
                writer.addDocument(doc);
            }

            writer.commit();
            System.out.println("Indexing completed.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}