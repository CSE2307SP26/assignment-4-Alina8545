package test;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	@BeforeEach
	void setup() {
		SpellChecker checker = new SpellChecker();
	}

	@Test
	void test() {
		fail("Not yet implemented");
		// 1. create the object to be tested 
		SpellChecker checker = new SpellChecker();

		//2. call the method being tested 
		int words = checker.getNumberOfWords();

		// 3. use assertion to valadiate 
		assertEquals(0, checker);
	}

	@Test
	void testAddingNewWord() {
		checker.addNewWord("cat");
		checker.addNewWord("dog");
		assertEquals(2, checker.getNumberOfWords());
	}

	@Test
	void testDublicatedWord() {
		checker.addNewWord("cat");
		assertEquals(1, checker.getNumberOfWords);
		checker.addNewWord("cat");
		assertEquals(1, checker.getNumberOfWords);
	}

	@Test
	void testWordCorrectlySpelled() {
		checker.addNewWord("sweater");
		boolean result = checker.checkCorrectSpelling(checker.get[0]);

		assertTrue(result);

		checker.addNewWord("hair");
		boolean result2 = checker.checkCorrectSpelling(checker.get[1]);

		assertTrue(result2);

		checker.addNewWord("head");
		boolean result3 = checker.checkCorrectSpelling(checker.get[2]);

		assertTrue(result3);

	}

	@Test 
	void testWordIncorrectlySpelled() {
		checker.addNewWord("prety");
		boolean result1 = checker.checkCorrectSpelling(checker.get[0]);

		assertFalse(result1);

		checker.addNewWord("cot");
		boolean result2 = checker.checkCorrectSpelling(checker.get[1]);

		assertFalse(result2);
	}

	@Test 
	void testIngoreCase() {
		checker.addNewWord("CAT");
		boolean result1 = checker.checkCorrectSpelling(checker.get[0]);
		assertTrue(result1);

		checker.addNewWord("CaT");
		boolean result2 = checker.checkCorrectSpelling(checker.get[1]);
		assertTrue(result2);

		checker.addNewWord("cAT");
		boolean result3 = checker.checkCorrectSpelling(checker.get[2]);
		assertTrue(result3);
	}

	@Test
	void testIncorrectSuggestWord() {
		assertEquals("pretty", checker.suggestCorretWord("prety"));
		assertEquals("bottle", checker.suggestCorretWord("bttle"));
		assertEquals("computer", checker.suggestCorretWord("coputer"));

	}

	@Test
	void testCorrectSuggestWord() {
		assertEquals("pretty", checker.suggestCorrectWord("pretty"));
		assertEquals("bottle", checker.suggestCorretWord("bottle"));
		assertEquals("computer", checker.suggestCorretWord("computer"));
	}

	@Test
	void testIngorePunctuation() {
		// test an function ability to ingore punctuation 
		assertEquals("pretty", checker.ingorePunctuation("pretty!!!!!!"));
		assertEquals("pretty", checker.ingorePunctuation("pretty................"));
		assertEquals("pretty", checker.ingorePunctuation("pretty????????????????????"));
	}

	@Test
	void testEmptyString() {
		// it should throw IllegalArgumentException when you are trying to add an null word and return false when check spelling of an empty string
		assertFalse(checker.checkCorrectSpelling(""));
		assertThrows(IllegalArgumentException.class, checker.addNewWord(null));
	}


}
