package com.estore.factory;

import com.estore.service.AccessoriesService;

public class Laptop implements AccessoriesService {

	@Override
	public String getSpecificProduct() {
		return "laptop";
	}

	
}
