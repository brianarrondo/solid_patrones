package org.formacion.abstractfactory.idioma;

import org.formacion.abstractfactory.Preguntas;
import org.formacion.abstractfactory.PreguntasEs;
import org.formacion.abstractfactory.Saludos;
import org.formacion.abstractfactory.SaludosEs;

public class IdiomaFactoryEs implements IAbstractFactoryIdioma {

	@Override
	public Preguntas CreatePreguntas() {
		return new PreguntasEs();
	}

	@Override
	public Saludos CreateSaludos() {
		return new SaludosEs();
	}

}
