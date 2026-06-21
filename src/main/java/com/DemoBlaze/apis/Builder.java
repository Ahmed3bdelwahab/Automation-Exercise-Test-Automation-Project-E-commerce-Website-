package com.DemoBlaze.apis;

import com.DemoBlaze.utils.dataReader.PropertyReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class Builder {
    private static final String baseURI = PropertyReader.getProperty("baseUrlApi");

    //build request specification
    public static RequestSpecification getUserManagementSpecification(Map<String, ?> formParams) {
        return new RequestSpecBuilder().setBaseUri(baseURI)
                .setContentType(ContentType.URLENC)
                .addFormParams(formParams)
                .build();


    }
}
