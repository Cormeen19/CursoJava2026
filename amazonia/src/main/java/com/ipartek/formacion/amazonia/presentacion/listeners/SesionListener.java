package com.ipartek.formacion.amazonia.presentacion.listeners;

import com.ipartek.formacion.amazonia.modelos.Carrito;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

/**
 * Application Lifecycle Listener implementation class SesionListener
 *
 */
@WebListener
public class SesionListener implements HttpSessionListener {

    public void sessionCreated(HttpSessionEvent se)  { 
         se.getSession().setAttribute("carrito", new Carrito());
    }

	
}
