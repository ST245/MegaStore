package com.estore.factory;

import com.estore.service.AccessoriesService;

public class Mobile implements AccessoriesService {

	@Override
	public String getSpecificProduct() {
		return "mobile";
	}

}
