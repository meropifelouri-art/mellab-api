package gr.unipi.meallab.services;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

import org.apache.http.HttpEntity;
import org.apache.http.HttpStatus;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;

import com.fasterxml.jackson.databind.ObjectMapper;

import gr.unipi.meallab.model1.MealDetails;
import gr.unipi.meallab.model1.MealInfo;
import gr.unipi.meallab.exception.MealLabAPIException;
import gr.unipi.meallab.model.themealdb.Meals;
import gr.unipi.meallab.model.themealdb.MealsResult;

/**
 * The meallab-api service (MealAPIService class) offers a library with various
 * methods for the user to communicate with the TheMealDB API.
 */
public class MealAPIService {
	
	private final String API_URL; // : https://www.themealdb.com/api/json/v1/1/
	
	
	
	public MealAPIService(String API_URL) {
		 this.API_URL = API_URL;
		
	}

	/**
	 * Search by name -- https://www.themealdb.com/api/json/v1/1/search.php?s=Arrabiata
	 * 
	 * @param name the name of the meal to search
	 * @return list of meal information
	 */
	public List<MealInfo> searchByName(String name) throws MealLabAPIException {
		
	    List<MealInfo> mealInfoList = new ArrayList<>();

	    try {
	        URIBuilder uriBuilder = new URIBuilder(API_URL + "search.php")
	                .addParameter("s", name);

	        // Κατασκευάζεται ένα URI object μέσω του URIBuilder
	        URI uri = uriBuilder.build();

	        // Κατασκευάζεται ένα HTTP get request
	        HttpGet getRequest = new HttpGet(uri);
	        
	        // Κατασκευάζεται ο HTTP client (κάτι σαν το Postman)
	        CloseableHttpClient httpclient = HttpClients.createDefault();

	        // Μέσω του HTTP client, στέλνεται το get request στο TheMealDB API
	        // και λαμβάνεται το αντίστοιχο response
	        CloseableHttpResponse response = httpclient.execute(getRequest);

	        // Από το response λαμβάνεται το body (το περιεχόμενο) του
	        // ως stream δεδομένων
	        HttpEntity entity = response.getEntity();

	        ObjectMapper mapper = new ObjectMapper();

	        if (response.getStatusLine().getStatusCode() != HttpStatus.SC_OK) {
	            throw new MealLabAPIException("Error occured on API call. HTTP code: "
	                    + response.getStatusLine().getStatusCode());
	        }

	        // Εδώ τοποθετείται το body του server response μαζί με την κλάση POJO
	        // και δημιουργείται ένα object του server response από την κλάση POJO
	        MealsResult generatedMealsResultObject = mapper.readValue(entity.getContent(), MealsResult.class);

	        // Αν δεν βρεθεί τίποτα, το TheMealDB γυρνάει meals = null
	        if (generatedMealsResultObject.getMeals() == null) {
	            return mealInfoList; // κενή λίστα
	        }

	        for (Meals m : generatedMealsResultObject.getMeals()) {
	            MealInfo info =
	                    new MealInfo(m.getIdMeal(), m.getStrMeal(), m.getStrMealThumb());
	            mealInfoList.add(info);
	        }

	    } catch (URISyntaxException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Problem with URI", e);
	    } catch (ClientProtocolException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Problem with Client Protocol", e);
	    } catch (IOException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Error requesting data from TheMealDB API", e);
	    }

	    return mealInfoList;
	}

	/**
	 * Search by ingredient -- https://www.themealdb.com/api/json/v1/1/filter.php?i=Chicken
	 * 
	 * @param ingredient an ingredient to filter the meals with
	 * @return list of meal information
	 */
	public List<MealInfo> searchByIngredient(String ingredient) throws MealLabAPIException {
		
	    List<MealInfo> mealInfoList = new ArrayList<>();

	    try {
	        URIBuilder uriBuilder = new URIBuilder(API_URL + "filter.php")
	                .addParameter("i", ingredient);

	        URI uri = uriBuilder.build();

	        HttpGet getRequest = new HttpGet(uri);
	        CloseableHttpClient httpclient = HttpClients.createDefault();

	        CloseableHttpResponse response = httpclient.execute(getRequest);

	        HttpEntity entity = response.getEntity();

	        ObjectMapper mapper = new ObjectMapper();

	        if (response.getStatusLine().getStatusCode() != HttpStatus.SC_OK) {
	            throw new MealLabAPIException("Error occured on API call. HTTP code: "
	                    + response.getStatusLine().getStatusCode());
	        }

	        MealsResult generatedMealsResultObject = mapper.readValue(entity.getContent(), MealsResult.class);

	        // Αν δεν βρεθεί τίποτα, το TheMealDB γυρνάει meals = null
	        if (generatedMealsResultObject.getMeals() == null) {
	            return mealInfoList; // κενή λίστα
	        }

	        for (Meals m : generatedMealsResultObject.getMeals()) {
	            MealInfo info = new MealInfo(m.getIdMeal(), m.getStrMeal(), m.getStrMealThumb());
	            mealInfoList.add(info);
	        }

	    } catch (URISyntaxException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Problem with URI", e);
	    } catch (ClientProtocolException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Problem with Client Protocol", e);
	    } catch (IOException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Error requesting data from TheMealDB API", e);
	    }

	    return mealInfoList;
	}

	
	// Lookup meal by id -- https://www.themealdb.com/api/json/v1/1/lookup.php?i=
	public Meals lookupMealById(String id) throws MealLabAPIException {
	    try {
	        URIBuilder uriBuilder = new URIBuilder(API_URL + "lookup.php")
	                .addParameter("i", id);

	        URI uri = uriBuilder.build();

	        HttpGet getRequest = new HttpGet(uri);
	        CloseableHttpClient httpclient = HttpClients.createDefault();

	        CloseableHttpResponse response = httpclient.execute(getRequest);

	        HttpEntity entity = response.getEntity();

	        ObjectMapper mapper = new ObjectMapper();

	        if (response.getStatusLine().getStatusCode() != HttpStatus.SC_OK) {
	            throw new MealLabAPIException("Error occured on API call. HTTP code: "
	                    + response.getStatusLine().getStatusCode());
	        }

	        MealsResult generatedMealsResultObject = mapper.readValue(entity.getContent(), MealsResult.class);

	        if (generatedMealsResultObject.getMeals() == null || generatedMealsResultObject.getMeals().isEmpty()) {
	            throw new MealLabAPIException("No meal found for id=" + id);
	        }

	        return generatedMealsResultObject.getMeals().get(0);

	    } catch (URISyntaxException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Problem with URI", e);
	    } catch (ClientProtocolException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Problem with Client Protocol", e);
	    } catch (IOException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Error requesting data from TheMealDB API", e);
	    }
	}
	
	// Random meal -- https://www.themealdb.com/api/json/v1/1/random.php
	public Meals getRandomMeal() throws MealLabAPIException {
	    try {
	        URIBuilder uriBuilder = new URIBuilder(API_URL + "random.php");
	        URI uri = uriBuilder.build();

	        HttpGet getRequest = new HttpGet(uri);
	        CloseableHttpClient httpclient = HttpClients.createDefault();

	        CloseableHttpResponse response = httpclient.execute(getRequest);

	        HttpEntity entity = response.getEntity();

	        ObjectMapper mapper = new ObjectMapper();

	        if (response.getStatusLine().getStatusCode() != HttpStatus.SC_OK) {
	            throw new MealLabAPIException("Error occured on API call. HTTP code: "
	                    + response.getStatusLine().getStatusCode());
	        }

	        MealsResult generatedMealsResultObject = mapper.readValue(entity.getContent(), MealsResult.class);

	        if (generatedMealsResultObject.getMeals() == null || generatedMealsResultObject.getMeals().isEmpty()) {
	            throw new MealLabAPIException("TheMealDB returned no meals for random.php");
	        }

	        return generatedMealsResultObject.getMeals().get(0);

	    } catch (URISyntaxException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Problem with URI", e);
	    } catch (ClientProtocolException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Problem with Client Protocol", e);
	    } catch (IOException e) {
	        e.printStackTrace();
	        throw new MealLabAPIException("Error requesting data from TheMealDB API", e);
	    }
	}
	// Wrapper method: returns obj for details screen based on lookup by id
	public MealDetails getMealDetailsById(String id) throws MealLabAPIException {
	    Meals meal = lookupMealById(id);
	    return new MealDetails(meal);
	}

	// Wrapper method: returns obj for details screen based on random meal
	public MealDetails getRandomMealDetails() throws MealLabAPIException {
	    Meals meal = getRandomMeal();
	    return new MealDetails(meal);
	}

}

