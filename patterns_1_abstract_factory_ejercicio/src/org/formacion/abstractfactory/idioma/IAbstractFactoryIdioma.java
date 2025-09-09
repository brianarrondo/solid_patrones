package org.formacion.abstractfactory.idioma;

import org.formacion.abstractfactory.Preguntas;
import org.formacion.abstractfactory.Saludos;

public interface IAbstractFactoryIdioma {
	Preguntas CreatePreguntas();

	Saludos CreateSaludos();
}
