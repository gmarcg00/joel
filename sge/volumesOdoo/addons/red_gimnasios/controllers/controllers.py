# -*- coding: utf-8 -*-
# from odoo import http


# class RedGimnasios(http.Controller):
#     @http.route('/red_gimnasios/red_gimnasios', auth='public')
#     def index(self, **kw):
#         return "Hello, world"

#     @http.route('/red_gimnasios/red_gimnasios/objects', auth='public')
#     def list(self, **kw):
#         return http.request.render('red_gimnasios.listing', {
#             'root': '/red_gimnasios/red_gimnasios',
#             'objects': http.request.env['red_gimnasios.red_gimnasios'].search([]),
#         })

#     @http.route('/red_gimnasios/red_gimnasios/objects/<model("red_gimnasios.red_gimnasios"):obj>', auth='public')
#     def object(self, obj, **kw):
#         return http.request.render('red_gimnasios.object', {
#             'object': obj
#         })
