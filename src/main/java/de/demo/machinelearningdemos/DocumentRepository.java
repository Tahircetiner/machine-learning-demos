package de.demo.machinelearningdemos;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class DocumentRepository {

	private final JdbcTemplate jdbc;

	public DocumentRepository(JdbcTemplate jdbc) {
		this.jdbc = jdbc;
	}

	public void save(UUID id, String content, float[] embedding) {
		jdbc.update("""
            INSERT INTO documents(id, content, embedding)
            VALUES (?, ?, ?)
        """,
			id,
			content,
			embedding);
	}
}
