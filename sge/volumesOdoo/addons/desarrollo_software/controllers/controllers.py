# -*- coding: utf-8 -*-
# from odoo import http


# class DesarrolloSoftware(http.Controller):
#     @http.route('/desarrollo_software/desarrollo_software', auth='public')
#     def index(self, **kw):
#         return "Hello, world"

#     @http.route('/desarrollo_software/desarrollo_software/objects', auth='public')
#     def list(self, **kw):
#         return http.request.render('desarrollo_software.listing', {
#             'root': '/desarrollo_software/desarrollo_software',
#             'objects': http.request.env['desarrollo_software.desarrollo_software'].search([]),
#         })

#     @http.route('/desarrollo_software/desarrollo_software/objects/<model("desarrollo_software.desarrollo_software"):obj>', auth='public')
#     def object(self, obj, **kw):
#         return http.request.render('desarrollo_software.object', {
#             'object': obj
#         })
