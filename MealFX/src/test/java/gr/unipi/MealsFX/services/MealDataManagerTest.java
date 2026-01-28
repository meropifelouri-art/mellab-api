package gr.unipi.MealsFX.services;

import static org.junit.Assert.*;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import com.fasterxml.jackson.databind.ObjectMapper;

import gr.unipi.MealsFX.MealDataManager;
import gr.unipi.meallab.model1.MealDetails;

public class MealDataManagerTest {
	
	@Rule
	public TemporaryFolder tmp = new TemporaryFolder();
	
	private File favFile;
	private File cookedFile;
	
	@Before
	public void setup() throws Exception {
		favFile = tmp.newFile("favorites.json");
		cookedFile = tmp.newFile("cooked.json");
		
		// Δείχνει στα προσωρινά paths
		MealDataManager.setFavFile(favFile.getAbsolutePath());
		MealDataManager.setCookedFile(cookedFile.getAbsolutePath());
		
		MealDataManager.getFavorites().clear();
		MealDataManager.getCooked().clear();
	}
	
	@After
	public void teardown() {
		// Επαναφορά ώστε άλλα tests να μην “κληρονομούν” paths
		MealDataManager.resetFilesToDefault();
	}

	@Test
	public void testLoadDataWhenFilesAreMissingEmptyLists() {
		assertTrue(favFile.delete());
		assertTrue(cookedFile.delete());
		
		MealDataManager.loadData();
		
		assertNotNull(MealDataManager.getFavorites());
		assertNotNull(MealDataManager.getCooked());
		assertEquals(0, MealDataManager.getFavorites().size());
		assertEquals(0, MealDataManager.getCooked().size());
	}
	
	@Test
	public void testLoadDataWithValidJSONLoadsLists() throws Exception {
		MealDetails m1 = new MealDetails();
		m1.setIdMeal("m1");
		m1.setStrMeal("Pasta");

		MealDetails m2 = new MealDetails();
		m2.setIdMeal("m2");
		m2.setStrMeal("Burger");
		
		ObjectMapper mapper = new ObjectMapper();

		List<MealDetails> favs = Arrays.asList(m1);
		List<MealDetails> cooked = Arrays.asList(m2);

		String favJson = mapper.writeValueAsString(favs);
		String cookedJson = mapper.writeValueAsString(cooked);
		
		Files.write(favFile.toPath(), favJson.getBytes(StandardCharsets.UTF_8));
		Files.write(cookedFile.toPath(), cookedJson.getBytes(StandardCharsets.UTF_8));
		
		MealDataManager.loadData();
		
		assertEquals(1, MealDataManager.getFavorites().size());
		assertEquals(1, MealDataManager.getCooked().size());
	}
	
	@Test
	public void testLoadDataWithInvalidJSONReturnsEmptyList() throws Exception {
		Files.write(favFile.toPath(), "NOT JSON".getBytes(StandardCharsets.UTF_8));
		Files.write(cookedFile.toPath(), "[]".getBytes(StandardCharsets.UTF_8));
		
		MealDataManager.loadData();
		
		assertEquals(0, MealDataManager.getFavorites().size());
		assertEquals(0, MealDataManager.getCooked().size());
	}
	
	@Test
	public void testAddToFavorites() {
		MealDetails m1 = new MealDetails();
		m1.setIdMeal("m1");
		m1.setStrMeal("Pasta");
		
		MealDataManager.addToFavorites(m1);
		
		assertEquals(1, MealDataManager.getFavorites().size());
	}
	
	@Test
	public void testRemoveFromFavoritesById() {
		MealDetails m1 = new MealDetails();
		m1.setIdMeal("m1");
		m1.setStrMeal("Pasta");
		
		MealDataManager.addToFavorites(m1);
		
		MealDataManager.removeFromFavoritesById("m1");
		
		assertEquals(0, MealDataManager.getFavorites().size());
		assertFalse(
			MealDataManager.getFavorites()
			.stream()
			.anyMatch(m -> "m1".equals(m.getIdMeal()))
		);
	}
	
	@Test
	public void testAddToCooked() {
		MealDetails m1 = new MealDetails();
		m1.setIdMeal("m1");
		m1.setStrMeal("Pasta");
		
		MealDataManager.addToCooked(m1);
		
		assertEquals(1, MealDataManager.getCooked().size());
	}
	
	@Test
	public void testRemoveFromCookedById() {
		MealDetails m1 = new MealDetails();
		m1.setIdMeal("m1");
		m1.setStrMeal("Pasta");
		
		MealDataManager.addToCooked(m1);
		
		MealDataManager.removeFromCookedById("m1");
		
		assertEquals(0, MealDataManager.getCooked().size());
		assertFalse(
				MealDataManager.getCooked()
				.stream()
				.anyMatch(m -> "m1".equals(m.getIdMeal()))
			);
	}

}
