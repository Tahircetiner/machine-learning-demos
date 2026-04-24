package de.demo.machinelearningdemos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DocumentIngestService {

	private final EmbeddingService embeddingService;
	private final DocumentRepository repository;

	@Autowired
	public DocumentIngestService(
		EmbeddingService embeddingService,
		DocumentRepository repository
	) {
		this.embeddingService = embeddingService;
		this.repository = repository;
	}

	public void ingest(String text) {
		float[] embedding = embeddingService.embed(text);
		repository.save(UUID.randomUUID(), text, embedding);
	}
}