package com.devsoftec.jaap.shared.infrastructure;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

public abstract class Config {

	protected List<Resource> searchMappingFiles(String segments, String extension) {
		PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
		try {
			String pattern = "classpath*:**" + segments + "*" + extension;
			Resource[] resources = resolver.getResources(pattern);
			return new ArrayList<>(Arrays.asList(resources));
		} catch (Exception e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}
}
