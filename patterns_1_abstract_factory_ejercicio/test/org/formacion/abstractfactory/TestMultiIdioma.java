package org.formacion.abstractfactory;

import static org.junit.Assert.*;

import org.formacion.abstractfactory.idioma.IdiomaFactoryEn;
import org.formacion.abstractfactory.idioma.IdiomaFactoryEs;
import org.junit.Test;

public class TestMultiIdioma {

	@Test
	public void test_es() {
		IdiomaFactoryEs idiomaEs = new IdiomaFactoryEs();
		Preguntas preguntas = idiomaEs.CreatePreguntas();
		
		assertEquals("¿qué hora es?", preguntas.preguntaHora() );
		assertEquals("¿qué tiempo hace?", preguntas.preguntaTiempo() );
		
		Saludos saludos = idiomaEs.CreateSaludos();
		
		assertEquals("buenos días", saludos.buenosDias());
		assertEquals("buenas tardes", saludos.buenasTardes());
	}
	
	@Test
	public void test_en() {
		IdiomaFactoryEn idiomaEn = new IdiomaFactoryEn();
		Preguntas preguntas = idiomaEn.CreatePreguntas();
		
		assertEquals("what time is it?", preguntas.preguntaHora() );
		assertEquals("how is the weather?", preguntas.preguntaTiempo() );
		
		Saludos saludos = idiomaEn.CreateSaludos();
		
		assertEquals("good morning", saludos.buenosDias());
		assertEquals("good afternoon", saludos.buenasTardes());
	}

}
