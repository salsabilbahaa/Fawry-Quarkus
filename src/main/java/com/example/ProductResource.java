package com.example;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    @Inject
    ProductRepository productRepository;

    @GET
    public List<Product> getProducts() {
        return productRepository.getAllProducts();
    }

    @GET
    @Path("/{id}")
    public Response getProductByID(@PathParam("id") int id){
        Product product = productRepository.getProductById(id);
        if(product == null){
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(product).build();
    }

    @POST
    public Response addProduct(Product product) {
        Product newProduct = productRepository.addProduct(product);
        return Response.status(Response.Status.CREATED).entity(newProduct).build();
    }

    @PUT
    public Response updateProduct(Product product) {
        if(productRepository.updateProduct(product)){
            return Response.ok(product).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path(("/{id}"))
    public Response deleteProduct(@PathParam("id") int id) {
        if (productRepository.deleteProduct(id)) {
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}
