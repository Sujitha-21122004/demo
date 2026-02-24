package com.gst.gstController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.gst.gstEntity.Gst;
import com.gst.gstService.GstService;

@RestController
public class GstController {
	@Autowired
	GstService gs;

	@PostMapping(value = "storeone")
	public String storeone(@RequestBody Gst g) {
		return gs.storeone(g);
	}

	@PostMapping(value = "storeob")
	public String storeob(@RequestBody List<Gst> g) {
		return gs.storeob(g);
	}
	
	@GetMapping(value="/getall")
	public List<Gst>getall() {
		return gs.getall();
	}
	
	@GetMapping(value="/getone/{a}")
	public Gst getone(@PathVariable int a) {
		return gs.getone(a);
	}
	
	
}
