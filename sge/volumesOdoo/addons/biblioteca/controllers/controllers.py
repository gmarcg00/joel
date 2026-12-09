# -*- coding: utf-8 -*-
from odoo import http
from odoo.http import Response
import json


class Academia(http.Controller):
    @http.route('/api/libros/disponibles', type = 'http', auth='public', csrf=False)
    def index(self, **kw):
        libros_disponibles = http.request.env['biblioteca.libro'].search([("disponible","=","True")])
        resultado = []
        for i in libros_disponibles:
            resultado.append({
                'name': i.name,
                'autor': i.autor,
            })

        response = Response(
            json.dumps(resultado),
            content_type = 'application/json',
            status = 200
        )

        return response


    @http.route('/api/prestamos/activos', type = 'http', auth='public', csrf=False)
    def index(self, **kw):
        prestamos_curso = http.request.env['biblioteca.prestamo'].search([("estado","=","curso")])
        resultado = []
        for i in prestamos_curso:
            resultado.append({
                'Socio': i.socio_id.name,
                'Libro': i.libro_id.name,
            })

        response = Response(
            json.dumps(resultado),
            content_type = 'application/json',
            status = 200
        )

        return response

    @http.route('/api/socios/<int:id>/prestamos', type = 'http', auth='public', csrf=False)
    def index(self, id):
        socio_id = http.request.env['biblioteca.socio'].search([("id","=",id)])
        if not socio_id:
            return Response(
                json.dumps({'msg':'No existe socio con el ID proporcionado'}),
                content_type = 'application/json',
                status = 404
            )

        resultado = []
        for i in socio_id.prestamo_id:
            resultado.append({
                'Libro': i.libro_id.name,
                'Fecha prestamo': i.fecha_prestamo.strftime('%Y-%m-%d'),
                'Fecha devolucion': i.fecha_devolucion.strftime('%Y-%m-%d'),
                'estado': i.estado
            })

        response = Response(
            json.dumps(resultado),
            content_type = 'application/json',
            status = 200
        )

        return response
        
        