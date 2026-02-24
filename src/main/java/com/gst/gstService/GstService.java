package com.gst.gstService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gst.gstDao.GstDao;
import com.gst.gstEntity.Gst;

@Service
public class GstService {
@Autowired
GstDao gd;
public String storeone(Gst g) {
	return gd.storeone(g);
}
public String storeob(List<Gst>g) {
	return gd.storeob(g);
}
public List<Gst>getall(){
	return gd.getall();
}
public Gst getone(int a) {
	return gd.getone(a);
}
}
