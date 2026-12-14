package com.baozistore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;

import tools.jackson.databind.cfg.CoercionAction;
import tools.jackson.databind.cfg.CoercionInputShape;
import tools.jackson.databind.type.LogicalType;

@SpringBootApplication
public class BaoziStoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(BaoziStoreApplication.class, args);
	}

	/**
	 * Impede conversões silenciosas do Jackson, que passam a resultar em HTTP 400:
	 * Boolean aceita somente true/false e inteiros não aceitam decimais nem textos.
	 */
	@Bean
	JsonMapperBuilderCustomizer tiposEstritos() {
		return builder -> builder
				.withCoercionConfig(LogicalType.Boolean, config -> config
						.setCoercion(CoercionInputShape.String, CoercionAction.Fail)
						.setCoercion(CoercionInputShape.EmptyString, CoercionAction.Fail)
						.setCoercion(CoercionInputShape.Integer, CoercionAction.Fail))
				.withCoercionConfig(LogicalType.Integer, config -> config
						.setCoercion(CoercionInputShape.String, CoercionAction.Fail)
						.setCoercion(CoercionInputShape.EmptyString, CoercionAction.Fail)
						.setCoercion(CoercionInputShape.Float, CoercionAction.Fail));
	}

}
