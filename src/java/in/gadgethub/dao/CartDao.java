/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub.dao;

import in.gadgethub.pojo.CartPojo;
import java.util.List;

/**
 *
 * @author HP
 */
public interface CartDao {
    public String addProductToCart(CartPojo cart);
    public String UpdateProductInCart(CartPojo cart);
    public List<CartPojo>getAllCartItems(String UserId);
    public int getCartItemCount(String userId,String itemId);
    public String removeProductFromCart(String userId,String prodId);
    public boolean removeAProduct(String userId,String prodId);
    
}
