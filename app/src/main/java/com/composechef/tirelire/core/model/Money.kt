package com.composechef.tirelire.core.model

/**
 * Une somme d'argent en euros, comptée en centimes : `1250` vaut 12,50 €.
 *
 * Un entier ne connaît pas les erreurs d'arrondi d'un `Double`, où `0.1 + 0.2` ne vaut pas
 * exactement `0.3`.
 */
data class Money(val cents: Long)
