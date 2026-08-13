package com.sist.web.service;

import java.util.List;

import com.sist.web.vo.RecipeDetailVO;
import com.sist.web.vo.RecipeVO;

/*
 *     user ===== DispatcherServlet
 *                       |
 *                    Service
 *                       |
 *                     Mapper
 *                       |
 *                     오라클
 *   
 * 
 */
public interface RecipeService {
	public int recipeCount();
	public RecipeDetailVO recipeDetailData(int no);
	public List<RecipeVO> recipeListData(int page);
	public int[] recipePages(int page);
	public int recipeTotalPage();
}
