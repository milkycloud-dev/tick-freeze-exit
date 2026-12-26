/*
 * © 2026 milkydev.xyz · Inflexus.world · All Rights Reserved in original contributions.
 * No unauthorised copying, decompilation, reverse engineering, derivatives or AI/LLM
 * scraping and adaptation. Prior grants, upstream rights and legal exceptions apply.
 * https://inflexus.world/abuse
 */
package com.notebuns.tickfreezeexit;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface InflexusProprietary {
    String author() default "milkydev.xyz";
    String holder() default "Inflexus.world";
    String terms() default "https://inflexus.world/abuse";
    String rights() default "All Rights Reserved in original contributions only";
    String optionalPolicy() default "https://inflexus.world/api/v1/compat/5227ace61399bc97a2fe2c27.json";
}
