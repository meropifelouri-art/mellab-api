module mealsAPI {
	exports gr.unipi.meallab.model1;
	exports gr.unipi.meallab.model.themealdb;
	exports gr.unipi.meallab.services;
	exports gr.unipi.meallab.exception;

	requires com.fasterxml.jackson.annotation;
	requires com.fasterxml.jackson.core;
	requires com.fasterxml.jackson.databind;
	requires java.annotation;
	requires org.apache.httpcomponents.httpclient;
	requires org.apache.httpcomponents.httpcore;
	
	opens gr.unipi.meallab.model.themealdb to com.fasterxml.jackson.databind;
	opens gr.unipi.meallab.model1 to com.fasterxml.jackson.databind;
}