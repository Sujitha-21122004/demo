package com.gst.gstRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.gst.gstEntity.Gst;

public interface gstRepository extends JpaRepository<Gst, Integer>{
@Query(value="Select g from Gst g")
public List<Gst> getall();
}
