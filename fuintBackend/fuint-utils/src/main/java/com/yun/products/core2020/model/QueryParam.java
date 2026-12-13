package com.yun.products.core2020.model;

import com.yun.products.core2020.annotations.Query;
import lombok.Data;

@Data
public class QueryParam {

    private String queryJoinGroup = Query.QueryGroup.DEFAULT;

}
