package com.utkuguneri.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * JSONPlaceholder "post" kaynağı. İstek gövdesi olarak serileştirilir,
 * yanıttan da nesneye çevrilebilir. id null ise JSON'a yazılmaz.
 *
 * @author Utku Güneri
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public record Post(Integer id, Integer userId, String title, String body) {
}
