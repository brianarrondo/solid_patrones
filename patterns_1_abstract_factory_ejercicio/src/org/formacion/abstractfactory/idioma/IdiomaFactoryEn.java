package org.formacion.abstractfactory.idioma;

import org.formacion.abstractfactory.Preguntas;
import org.formacion.abstractfactory.PreguntasEn;
import org.formacion.abstractfactory.Saludos;
import org.formacion.abstractfactory.SaludosEn;

public class IdiomaFactoryEn implements IAbstractFactoryIdioma {

	@Override
	public Preguntas CreatePreguntas() {
		return new PreguntasEn();
	}

	@Override
	public Saludos CreateSaludos() {
		return new SaludosEn();
	}

}
