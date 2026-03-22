package com.syf.offerManagement.filters;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.syf.offerManagement.service.JWTService;
import com.syf.offerManagement.service.MyUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTFilter  extends OncePerRequestFilter{
	
	@Autowired
	JWTService jwtService;
	
	@Autowired
	ApplicationContext context;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		final String authHeader = request.getHeader("Authorization");
		 String jwt = null;
		 String userName = null;
		
		if(authHeader!=null && authHeader.startsWith("Bearer")) {
			jwt = authHeader.substring(7);
			userName = jwtService.extractUsername(jwt);
		}
		if(userName!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			UserDetails userDetails = context.getBean(MyUserDetailsService.class).loadUserByUsername(userName);
			if(jwtService.validateToken(jwt, userDetails)) {
//				System.out.println(userDetails.getAuthorities());
				UsernamePasswordAuthenticationToken authtoken =    new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
				authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authtoken);
			}

			
			
		}
		filterChain.doFilter(request, response);
		
		
	}

}
