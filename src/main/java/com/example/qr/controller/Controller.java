package com.example.qr.controller;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.qr.service.ServiceClass;
import com.google.zxing.WriterException;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/qr")
@RequiredArgsConstructor
public class Controller {
	
	private final ServiceClass serviceClass;

	@PostMapping("/message")
	public ResponseEntity<?> generateQr(@RequestParam String msg) throws WriterException, IOException{
		
		byte[] qr=serviceClass.generateQr(msg);
		
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=qr.png")
				.contentType(MediaType.IMAGE_PNG)
				.body(qr);
		
	}
}
