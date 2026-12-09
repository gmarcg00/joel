# -*- coding: utf-8 -*-
from odoo import http
from odoo.http import Response
import json


class Academia(http.Controller):
    @http.route('/academia/academia', type = 'http', auth='public', website=True)
    def index(self, **kw):
        return http.request.render('academia.plantilla',{})
    
    @http.route('/academia/alumnos', type = 'http', auth='public', website=True)
    def cpu_list(self,**kw):
        alumnos = http.request.env['academia.alumno'].search([("name","=","paco")])
        return http.request.render('academia.plantilla_alumnos',{
            'alumnos':alumnos
        })

    @http.route('/academia/alumnos/json', type = 'http', auth='public', csrf=False)
    def cpu_list(self,**kw):
        alumnos = http.request.env['academia.alumno'].search([])
        resultado = []
        for alumno in alumnos:
            resultado.append({
                'name': alumno.name,
                'dni': alumno.dni,
            })

        response = Response(
            json.dumps(resultado),
            content_type = 'application/json',
            status = 200
        )

        return response
