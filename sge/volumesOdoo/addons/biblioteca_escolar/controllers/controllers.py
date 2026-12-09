# -*- coding: utf-8 -*-
# from odoo import http


# class BibliotecaEscolar(http.Controller):
#     @http.route('/biblioteca_escolar/biblioteca_escolar', auth='public')
#     def index(self, **kw):
#         return "Hello, world"

#     @http.route('/biblioteca_escolar/biblioteca_escolar/objects', auth='public')
#     def list(self, **kw):
#         return http.request.render('biblioteca_escolar.listing', {
#             'root': '/biblioteca_escolar/biblioteca_escolar',
#             'objects': http.request.env['biblioteca_escolar.biblioteca_escolar'].search([]),
#         })

#     @http.route('/biblioteca_escolar/biblioteca_escolar/objects/<model("biblioteca_escolar.biblioteca_escolar"):obj>', auth='public')
#     def object(self, obj, **kw):
#         return http.request.render('biblioteca_escolar.object', {
#             'object': obj
#         })
