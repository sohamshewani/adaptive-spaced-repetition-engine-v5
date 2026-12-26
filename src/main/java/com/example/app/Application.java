package com.example.app;
import com.example.engine.AlgorithmEngine;
import com.example.service.ExportService;
public class Application {
	public static void main(String[] args) {
		AlgorithmEngine engine = new AlgorithmEngine();
		ExportService exportService = new ExportService(engine);
		// Additional initialization and setup
	}
}