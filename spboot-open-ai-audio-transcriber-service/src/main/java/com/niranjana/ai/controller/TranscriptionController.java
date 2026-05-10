package com.niranjana.ai.controller;

import java.io.File;

import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.ai.audio.transcription.AudioTranscriptionResponse;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.ai.openai.OpenAiAudioTranscriptionOptions;
import org.springframework.ai.openai.api.OpenAiAudioApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/transcribe")
public class TranscriptionController  {
	

	private final OpenAiAudioTranscriptionModel transcriptionModel;

    public TranscriptionController(OpenAiAudioTranscriptionModel transcriptionModel) {
        this.transcriptionModel = transcriptionModel;
    }


	@PostMapping
	public ResponseEntity<String> transcribeAudio(@RequestParam("file") MultipartFile file) {

	    if (file.isEmpty()) {
	        return ResponseEntity.badRequest().body("File is empty");
	    }

	    File tempFile = null;

	    try {
	        String originalFileName = file.getOriginalFilename();
	        String extension = originalFileName.substring(originalFileName.lastIndexOf("."));

	        tempFile = File.createTempFile("audio", extension);
	        file.transferTo(tempFile);

	        OpenAiAudioTranscriptionOptions options = OpenAiAudioTranscriptionOptions.builder()
	                .responseFormat(OpenAiAudioApi.TranscriptResponseFormat.TEXT)
	                .language("en")
	                .temperature(0f)
	                .build();

	        AudioTranscriptionPrompt request =
	                new AudioTranscriptionPrompt(new FileSystemResource(tempFile), options);

	        AudioTranscriptionResponse response = transcriptionModel.call(request);

	        return ResponseEntity.ok(response.getResult().getOutput());

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Transcription failed: " + e.getMessage());
	    } finally {
	        if (tempFile != null && tempFile.exists()) {
	            tempFile.delete();
	        }
	    }
	}
}
