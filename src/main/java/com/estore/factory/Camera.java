package com.estore.factory;

import com.estore.service.AccessoriesService;

public class Camera implements AccessoriesService {

	@Override
	public String getSpecificProduct() {
		return "camera";
	}

}
