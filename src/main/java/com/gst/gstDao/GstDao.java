package com.gst.gstDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.gst.gstEntity.Gst;
import com.gst.gstRepository.gstRepository;

@Repository
public class GstDao {
@Autowired 
gstRepository gr;
public String storeone(Gst g) {
	gr.save(g);
	return "Elements are stored successfully";
}
public String storeob(List<Gst>g) {
    gr.saveAll(g);
	return "Stored successfully";
}
public List<Gst>getall(){
	return gr.getall();
}
public Gst getone(int a) {
	Gst g=gr.findById(a).get();
	return g;
}
}