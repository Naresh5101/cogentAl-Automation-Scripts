package Tests;

import org.testng.Reporter;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.StartPage;

public class NewChatTest extends BaseTest {

    @Test
    public void askMultipleQuestionsInSameChat() throws InterruptedException {
        StartPage start = new StartPage(driver);
        start.cookies();
        start.Visualize();

        String[] prompts = {
            "Explain normalization in databases",
            "What is the difference between INNER JOIN and OUTER JOIN?",
            "Define ACID properties in DBMS",
            "Explain indexing and its types",
            "Difference between clustered and non-clustered index?",
            "What is a primary key?",
            "Difference between primary key and unique key?",
            "What is a foreign key?",
            "Explain composite key",
            "Define candidate key",
            "What are stored procedures?",
            "When would you use a trigger?",
            "What is a view in SQL?",
            "Difference between DELETE, TRUNCATE, and DROP?",
            "Explain transaction isolation levels",
            "What is deadlock?",
            "How to prevent SQL injection?",
            "What is database sharding?",
            "Explain replication in databases",
            "Define schema in SQL",
            "Difference between SQL and NoSQL?",
            "When to use MongoDB?",
            "What is indexing in MongoDB?",
            "Explain CAP theorem",
            "Define eventual consistency",
            "Explain role of ORM frameworks",
            "What is lazy loading?",
            "Explain eager loading",
            "What is connection pooling?",
            "Why use prepared statements?",
            "Explain data warehouse",
            "Difference between OLTP and OLAP",
            "What is ETL process?",
            "What are materialized views?",
            "Explain partitioning in databases",
            "What is query optimization?",
            "Importance of execution plan",
            "Explain B-tree index",
            "What is hashing in DB?",
            "Explain surrogate key",
            "Difference between logical and physical schema",
            "What is a self join?",
            "What are correlated subqueries?",
            "Explain window functions",
            "What is recursive query?",
            "Explain pivot in SQL",
            "What are common table expressions (CTEs)?",
            "Difference between schema-on-read and schema-on-write",
            "Define data lake and how it differs from a DB"
        };

        // Loop through all prompts in the same chat
        for (int i = 0; i < prompts.length; i++) {
            Reporter.log("Asking question " + (i + 1) + ": " + prompts[i], true);
            start.sendPrompt(prompts[i]);     
            Thread.sleep(7000);
        }
    }
}
